
import sys
from pathlib import Path

# Add the generator directory to Python's import path
sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from app import generate_market_data


def test_generates_five_stock_events():
    events = generate_market_data()

    assert len(events) == 5


def test_events_contain_required_fields():
    events = generate_market_data()

    required_fields = {
        "event_id",
        "symbol",
        "price",
        "volume",
        "timestamp"
    }

    for event in events:
        assert required_fields.issubset(event.keys())


def test_stock_prices_are_positive():
    events = generate_market_data()

    for event in events:
        assert event["price"] > 0


def test_volume_is_within_expected_range():
    events = generate_market_data()

    for event in events:
        assert 100 <= event["volume"] <= 10000
