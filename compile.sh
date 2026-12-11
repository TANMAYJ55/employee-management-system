#!/bin/bash
mkdir -p out
javac -d out -cp "lib/*" $(find src -name "*.java") && echo "Compiled."
