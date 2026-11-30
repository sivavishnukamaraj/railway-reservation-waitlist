#!/bin/bash
# Compiles and runs a scripted demo showing CONFIRMED and WAITING LIST bookings.
cd "$(dirname "$0")/src" && javac RailwayReservationSystem.java && \
printf '1\n2\n12601\nArun Kumar\n20\n2\n12601\nMeena Iyer\n22\n2\n12601\nPriya Shah\n19\n3\n4\nRS1003\n5\n' \
| java RailwayReservationSystem
