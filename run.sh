#!/usr/bin/env sh
set -e

mkdir -p out
find src/main/java -name '*.java' | sed 's/.*/"&"/' > out/sources.txt

javac -encoding UTF-8 -d out @out/sources.txt
java -Dfile.encoding=UTF-8 -cp out by.gstu.shop.Main
