#!/bin/sh
set -eu
cd "$(dirname "$0")"
mkdir -p out
find src -name '*.java' > sources.txt
javac --release 21 --add-modules jdk.httpserver -d out @sources.txt
