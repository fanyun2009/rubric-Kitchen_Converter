#!/bin/bash
NAMESPACE="${1:-codebase_b1076_app}"
docker build -t "$NAMESPACE" .