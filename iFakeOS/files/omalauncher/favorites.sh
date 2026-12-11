#!/usr/bin/env bash
set -euo pipefail

cd -- "$(dirname -- "$0")"
action=${1:?Missing favorite action}
key=${2:?Missing app key}

exec 9>favorites.lock
flock -x 9
temporary=$(mktemp .favorites.XXXXXX)
trap 'rm -f -- "$temporary"' EXIT

case "$action" in
  add)
    jq --arg key "$key" --argjson installed "${3:?Missing installed app list}" '
      map(select(. as $saved | $installed | index($saved))) as $available
      | if ($available | index($key)) != null or ($available | length) >= 5
        then $available else $available + [$key] end
    ' favorites.json > "$temporary"
    ;;
  remove)
    jq --arg key "$key" 'map(select(. != $key))' favorites.json > "$temporary"
    ;;
  *) exit 2 ;;
esac

mv -f -- "$temporary" favorites.json
