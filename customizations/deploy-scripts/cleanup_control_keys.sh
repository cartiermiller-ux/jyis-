#!/bin/bash
export LC_ALL=C
RC="redis-cli -p 6381 -a __REDIS_PASSWORD__"
echo '=== scan control keys in db0-3 ==='
for db in 0 1 2 3; do
  echo "--- db $db ---"
  $RC -n $db --scan 2>/dev/null | grep -E 'controlOrder|optionPerson|optionGlobal' | head -10
done
echo '=== delete in db0-3 ==='
for db in 0 1 2 3; do
  $RC -n $db DEL controlOrder controlOrderRules optionPersonControlList optionPersonControlMap optionGlobalControlList 2>/dev/null
done
echo '=== after ==='
for db in 0 1 2 3; do
  echo "--- db $db ---"
  $RC -n $db --scan 2>/dev/null | grep -E 'controlOrder|optionPerson|optionGlobal' | head -5
done
echo done
