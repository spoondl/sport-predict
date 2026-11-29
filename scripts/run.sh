#!/bin/bash
# Compiles and runs Sport-Predict.
# cd to the repo root first so the program can find the data/ folder
# no matter where this script is run from.
mkdir -p out
if ! javac -d out src/*.java; then
    echo "Compile failed. Fix the errors above and try again."
    exit 1
fi

java -cp out Main
