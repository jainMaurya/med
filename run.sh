#!/bin/sh
set -eu
cd "$(dirname "$0")"
./build.sh
exec java --add-modules jdk.httpserver -cp out com.medsphere.web.Main
