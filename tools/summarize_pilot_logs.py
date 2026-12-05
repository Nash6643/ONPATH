#!/usr/bin/env python3
"""
Summarizes offline pilot logs exported from PATHVISION AI.
Usage: python tools/summarize_pilot_logs.py path/to/pathvision_pilot_logs.csv
"""

import csv
import sys
from collections import Counter


def summarize_csv(csv_path: str) -> None:
    event_counts: Counter[str] = Counter()
    total_rows = 0

    with open(csv_path, mode="r", encoding="utf-8", newline="") as f:
        reader = csv.DictReader(f)
        for row in reader:
            total_rows += 1
            event_type = (row.get("event_type") or "UNKNOWN").strip()
            event_counts[event_type] += 1

    print(f"Total logged events: {total_rows}")
    for event_type, count in sorted(event_counts.items()):
        print(f"  - {event_type}: {count}")


def main() -> int:
    if len(sys.argv) < 2:
        print("Usage: python tools/summarize_pilot_logs.py <path_to_csv>")
        return 1
    summarize_csv(sys.argv[1])
    return 0


if __name__ == "__main__":
    sys.exit(main())