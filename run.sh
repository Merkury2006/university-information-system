#!/usr/bin/env sh
set -e
cd "$(dirname "$0")"

echo "[1/2] Компиляция исходного кода..."
rm -rf out
mkdir -p out
find src/main/java -name '*.java' > sources.txt
javac -encoding UTF-8 -d out @sources.txt
rm -f sources.txt
echo "      Компиляция завершена успешно."
echo
echo "[2/2] Запуск университетской информационной системы..."
echo

java -cp out ru.university.uis.UniversityApp
