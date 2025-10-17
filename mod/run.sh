#!/bin/bash
echo "🔨 Building..."
./gradlew assemble --console=rich

if [ $? -eq 0 ]; then
  echo "🚀 Launching client..."
  ./gradlew runClient --console=rich
else
  echo "❌ Build failed — not launching."
fi
