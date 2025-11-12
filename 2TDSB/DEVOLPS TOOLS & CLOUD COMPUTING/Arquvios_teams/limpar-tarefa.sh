TASK=$(date +%m-%d)

az group list --tag Tarefa=$TASK -o tsv --query '[].[name]' | while read -r group; do
  echo "Deleting group: $group"
  az group delete -g "$group" --yes --no-wait
done