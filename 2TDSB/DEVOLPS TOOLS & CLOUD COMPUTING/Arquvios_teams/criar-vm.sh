TASK=$(date +%m-%d)
AULA=$(date +%m-%d-%H%M)
UBUNTU="Canonical:ubuntu-24_04-lts:server:24.04.202502210"
# VM_SIZE="Standard_B1ls"
VM_SIZE="Standard_B2s"
LOCATION="brazilsouth"

az group create -g rg-aula-$AULA-2tdsb-$LOCATION -l $LOCATION --tags Tarefa=$TASK

az network vnet create -n vnet-aula-$AULA-2tdsb-$LOCATION -g rg-aula-$AULA-2tdsb-$LOCATION --tags Tarefa=$TASK

az network vnet subnet create -n snet-aula-$AULA-2tdsb-main -g rg-aula-$AULA-2tdsb-$LOCATION --vnet-name vnet-aula-$AULA-2tdsb-$LOCATION --address-prefixes 10.0.0.0/24

az network nsg create -n nsg-aula-$AULA-2tdsb-$LOCATION -g rg-aula-$AULA-2tdsb-$LOCATION --tags Tarefa=$TASK

az network nsg rule create -n ssh --nsg-name nsg-aula-$AULA-2tdsb-$LOCATION --priority 1000 --direction Inbound --destination-address-prefixes VirtualNetwork --destination-port-ranges 22 -g rg-aula-$AULA-2tdsb-$LOCATION --protocol Tcp

az vm create -n vm-aula-$AULA-2tdsb-$LOCATION -g rg-aula-$AULA-2tdsb-$LOCATION --image $UBUNTU --size $VM_SIZE --vnet-name  vnet-aula-$AULA-2tdsb-$LOCATION --subnet snet-aula-$AULA-2tdsb-main --nsg nsg-aula-$AULA-2tdsb-$LOCATION --authentication-type password --admin-username azureuser --admin-password Fiap2TDSB2025
