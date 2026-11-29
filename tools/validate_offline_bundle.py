#!/usr/bin/env python3
"""
Validates offline assets (SQLite pedestrian graph and TFLite models)
before packaging an offline PATHVISION AI build.
"""

import os
import sqlite3
import sys

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), ".."))
DB_FILE = os.path.join(ROOT, "app/src/main/assets/maps/istanbul_pedestrian.sqlite")
DETECTOR_FILE = os.path.join(ROOT, "app/src/main/assets/models/detector.tflite")


def main() -> int:
    errors = []

    if not os.path.isfile(DB_FILE) or os.path.getsize(DB_FILE) == 0:
        errors.append(f"Missing or empty SQLite map database: {DB_FILE}")
    else:
        conn = sqlite3.connect(DB_FILE)
        cur = conn.cursor()
        cur.execute("SELECT COUNT(*) FROM pedestrian_edges")
        edge_count = cur.fetchone()[0]
        conn.close()
        print(f"[INFO] SQLite pedestrian_edges count: {edge_count}")
        if edge_count == 0:
            errors.append("pedestrian_edges table has 0 rows.")

    if not os.path.isfile(DETECTOR_FILE) or os.path.getsize(DETECTOR_FILE) == 0:
        errors.append(f"Missing or empty TFLite detector model: {DETECTOR_FILE}")
    else:
        print(f"[INFO] Detector model size (bytes): {os.path.getsize(DETECTOR_FILE)}")

    if errors:
        for err in errors:
            print(f"[ERROR] {err}")
        return 1

    print("[OK] Offline bundle validation passed.")
    return 0


if __name__ == "__main__":
    sys.exit(main())