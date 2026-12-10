#!/usr/bin/env bash
set -e
echo "============================================================"
echo "🚀 Welcome to SSD Week 9: Streams, Stash, Revert & Projects!"
echo "============================================================"
CURRENT_STEP=$(cat .github/current_step.txt 2>/dev/null | tr -d '[:space:]' || echo "0")
if [ "$CURRENT_STEP" = "0" ]; then
  git checkout main 2>/dev/null || true
  git commit --allow-empty -m "chore: start week 9 streams & git lab"
  git push origin main
  echo "✅ Pushed! Check your GitHub Issues tab in ~15 seconds, then run 'git pull origin main'."
else
  echo "ℹ️  Lab is at Step $CURRENT_STEP. Check your GitHub Issues tab!"
fi
