#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
GRADLE_VERSION="${GRADLE_VERSION:-8.10.2}"
GRADLE_HOME="${ROOT_DIR}/.gradle-local/gradle-${GRADLE_VERSION}"
GRADLE_BIN="${GRADLE_HOME}/bin/gradle"
DIST_URL="https://services.gradle.org/distributions/gradle-${GRADLE_VERSION}-bin.zip"
DIST_ZIP="${ROOT_DIR}/.gradle-local/gradle-${GRADLE_VERSION}-bin.zip"

if [[ ! -x "${GRADLE_BIN}" ]]; then
  mkdir -p "${ROOT_DIR}/.gradle-local"
  echo "Downloading Gradle ${GRADLE_VERSION}..."
  curl -L "${DIST_URL}" -o "${DIST_ZIP}"
  unzip -q "${DIST_ZIP}" -d "${ROOT_DIR}/.gradle-local"
fi

cd "${ROOT_DIR}"
exec "${GRADLE_BIN}" bootRun --args='--spring.profiles.active=local'
