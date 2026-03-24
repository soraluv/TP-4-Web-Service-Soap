import zeep

# URL du WSDL de ton serveur Java
wsdl = 'http://localhost:9001/banque?wsdl'

# Création du client
client = zeep.Client(wsdl=wsdl)

# Appel de la méthode getSolde pour le compte ID 1
solde = client.service.getSolde(1)
print(f"Le solde du compte 1 est de : {solde} DH")

# Appel pour récupérer l'objet Compte
compte = client.service.getCompte(1)
print(f"Détails du compte : ID={compte.id}, Solde={compte.solde}")