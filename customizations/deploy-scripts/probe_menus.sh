#!/bin/bash
export LC_ALL=C
echo '=== admin permission/menu table columns ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SHOW TABLES FROM ex76483 LIKE '%menu%';" 2>/dev/null
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SHOW COLUMNS FROM ex76483.admin_permission;" 2>/dev/null
echo '=== menu rows containing control/单控/订单/秒合约/预设 ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT id,parent_id,title,path,name FROM ex76483.admin_permission WHERE title LIKE '%控制%' OR title LIKE '%订单%' OR title LIKE '%秒合约%' OR title LIKE '%预设%' OR path LIKE '%control%' OR path LIKE '%second%' ORDER BY parent_id,id;" 2>/dev/null
