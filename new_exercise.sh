#!/bin/sh

# Check if argument is provided
if [ -z "$1" ]; then
  echo "Usage: $0 ExerciseName"
  exit 1
fi

pr=$1

mkdir -p "$pr"
cat > "$pr/$pr.java" <<EOF
public class $pr {
    // your code here
}
EOF

echo "Created new exercise: $pr/$pr.java"