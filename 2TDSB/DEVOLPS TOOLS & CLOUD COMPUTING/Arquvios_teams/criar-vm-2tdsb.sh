AULA="04-08"
# VM_SIZE="Standard_B1ls"
VM_SIZE="Standard_B2s"

az group create -g rg-aula-$AULA-2tdsb-brazilsouth -l brazilsouth --tags Tarefa=201

az network vnet create -n vnet-aula-$AULA-2tdsb-brazilsouth -g rg-aula-$AULA-2tdsb-brazilsouth --tags Tarefa=201

az network vnet subnet create -n snet-aula-$AULA-2tdsb-main -g rg-aula-$AULA-2tdsb-brazilsouth --vnet-name vnet-aula-$AULA-2tdsb-brazilsouth --address-prefixes 10.0.0.0/24

az network nsg create -n nsg-aula-$AULA-2tdsb-brazilsouth -g rg-aula-$AULA-2tdsb-brazilsouth --tags Tarefa=201

az network nsg rule create -n ssh --nsg-name nsg-aula-$AULA-2tdsb-brazilsouth --priority 1000 --direction Inbound --destination-address-prefixes VirtualNetwork --destination-port-ranges 22 -g rg-aula-$AULA-2tdsb-brazilsouth --protocol Tcp

az vm create -n vm-aula-$AULA-2tdsb-brazilsouth -g rg-aula-$AULA-2tdsb-brazilsouth --image Canonical:ubuntu-24_04-lts:server:24.04.202502210 --size $VM_SIZE --vnet-name  vnet-aula-$AULA-2tdsb-brazilsouth --subnet snet-aula-$AULA-2tdsb-main --nsg nsg-aula-$AULA-2tdsb-brazilsouth --authentication-type password --admin-username azureuser --admin-password Fiap2TDSB2025
