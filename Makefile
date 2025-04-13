# Makefile pour compiler et exécuter GameBook

# Répertoire source
SRC_DIR = src/main/java/gamebook
# Répertoire de sortie pour les .class
BIN_DIR = bin/gamebook
# Fichier principal
MAIN_CLASS = gamebook.Main

# Règle par défaut : compiler uniquement
all: compile

# Règle pour compiler le projet
compile:
	@echo "Compilation du projet..."
	mkdir -p $(BIN_DIR)  # Crée le répertoire de sortie si il n'existe pas
	javac -d $(BIN_DIR) $(SRC_DIR)/*.java

# Règle pour exécuter le projet
run: compile
	@echo "Exécution de l'application..."
	java -cp $(BIN_DIR) $(MAIN_CLASS)

# Règle pour nettoyer le répertoire bin
clean:
	@echo "Nettoyage des fichiers compilés..."
	rm -rf $(BIN_DIR)/*
