#!/bin/bash
# Կոմպիլյացիա և գործարկում (macOS / Linux)
cd "$(dirname "$0")"
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java") && java -Dfile.encoding=UTF-8 -cp out com.physcalc.Main
