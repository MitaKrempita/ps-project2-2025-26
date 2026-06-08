#!/bin/bash
set -e

RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m'

info()  { echo -e "${GREEN}==> $1${NC}"; }
warn()  { echo -e "${YELLOW}[!] $1${NC}"; }
error() { echo -e "${RED}[x] $1${NC}"; }

# Provera da li je Docker pokrenut
info "Provera Docker infrastrukture..."
if ! docker info > /dev/null 2>&1; then
    error "Docker nije pokrenut. Pokrenite Docker i probajte ponovo."
    exit 1
fi

if ! docker compose version > /dev/null 2>&1; then
    error "docker compose nije dostupan."
    exit 1
fi

info "Docker je aktivan."

# Ciscenje starih resursa
info "Ciscenje prethodno pokrenutih kontejnera i volumena..."
docker compose down -v --remove-orphans 2>/dev/null || true
docker image prune -f > /dev/null 2>&1 || true

# Izgradnja i pokretanje
info "Izgradnja i pokretanje celokupnog sistema..."
docker compose up --build -d

# Funkcija za health check
check_health() {
    local name="$1"
    local url="$2"
    local retries=24
    local i=0

    printf "  Cekanje na %-30s" "$name..."
    while [ $i -lt $retries ]; do
        if curl -sf "$url" > /dev/null 2>&1; then
            echo -e " ${GREEN}OK${NC}"
            return 0
        fi
        sleep 5
        i=$((i + 1))
        printf "."
    done
    echo -e " ${RED}TIMEOUT${NC}"
    return 1
}

echo ""
info "Verifikacija statusa servisa (max 2 min po servisu)..."

check_health "Config Service"  "http://localhost:8888/actuator/health"
check_health "Gateway"         "http://localhost:8083/actuator/health"
check_health "RabbitMQ"        "http://localhost:15672"
check_health "Loki"            "http://localhost:3100/ready"
check_health "Grafana"         "http://localhost:3000/api/health"

echo ""
info "Sistem je spreman!"
echo ""
echo "  Gateway:       http://localhost:8083"
echo "  Grafana:       http://localhost:3000    (admin / admin)"
echo "  RabbitMQ UI:   http://localhost:15672   (ecotravel / ecotravel123)"
echo "  Adminer:       http://localhost:8090"
echo "  Prometheus:    http://localhost:9090"
echo ""
echo "  Horizontalno skaliranje smestaj-service (3 instance):"
echo "  docker compose up -d --scale smestaj-service=3"
