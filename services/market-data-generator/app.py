
import json
import random
import time
import uuid
import os
from datetime import datetime, timezone
from kafka import KafkaProducer

# Get Kafka address from environment variable
bootstrap_servers = os.getenv(
    "KAFKA_BOOTSTRAP_SERVERS",
    "localhost:9092"
)

# Initial simulated stock prices
stocks = {
    "AAPL": 250.00,
    "MSFT": 425.00,
    "AMZN": 220.00,
    "GOOGL": 185.00,
    "META": 600.00
}


def generate_market_data():

    market_events = []

    for symbol, current_price in stocks.items():

        # Generate random price movement
        price_change = random.uniform(-0.5, 0.5)

        # Calculate updated stock price
        new_price = current_price * (1 + price_change / 100)

        # Update stock price
        stocks[symbol] = round(new_price, 2)

        # Create market event
        event = {
            "event_id": str(uuid.uuid4()),
            "symbol": symbol,
            "price": stocks[symbol],
            "volume": random.randint(100, 10000),
            "timestamp": datetime.now(timezone.utc).isoformat()
        }

        market_events.append(event)

    return market_events


def main():

    print("Connecting to Kafka...")

    producer = None

    try:
        producer = KafkaProducer(
            bootstrap_servers=bootstrap_servers,
            key_serializer=lambda key: key.encode("utf-8"),
            value_serializer=lambda value: json.dumps(value).encode("utf-8"),
            acks="all",
            retries=5
        )

        print("Connected to Kafka!")
        print("Publishing market data events...")

        while True:

            events = generate_market_data()

            for event in events:

                future = producer.send(
                    "market-data",
                    key=event["symbol"],
                    value=event
                )

                metadata = future.get(timeout=10)

                print(
                    f"Published {event['symbol']} | "
                    f"Topic: {metadata.topic} | "
                    f"Partition: {metadata.partition} | "
                    f"Offset: {metadata.offset}"
                )

            time.sleep(2)

    except KeyboardInterrupt:
        print("Stopping market data generator...")

    except Exception as e:
        print(f"Market data generator error: {e}")
        raise

    finally:
        if producer is not None:
            producer.flush()
            producer.close()


if __name__ == "__main__":
    main()
