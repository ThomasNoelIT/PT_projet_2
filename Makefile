# # Makefile pour compiler et exécuter GameBook

# # Répertoire source
# SRC_DIR = src/main/java/gamebook
# # Répertoire de sortie pour les .class
# BIN_DIR = bin
# # Fichier principal
# MAIN_CLASS = gamebook.Main

# # Règle par défaut : compiler uniquement
# all: compile

# # Règle pour compiler le projet
# compile:
# 	@echo "Compilation du projet..."
# 	mkdir -p $(BIN_DIR)  # Crée le répertoire de sortie si il n'existe pas
# 	javac -d $(BIN_DIR) $(SRC_DIR)/*.java

# # Règle pour exécuter le projet
# run: compile
# 	@echo "Exécution de l'application..."
# 	java -cp $(BIN_DIR) $(MAIN_CLASS)

# # Règle pour nettoyer le répertoire bin
# clean:
# 	@echo "Nettoyage des fichiers compilés..."
# 	rm -rf $(BIN_DIR)/*






# # Répertoire source (sans les tests)
# SRC_DIR = src/main/java/gamebook
# # Répertoire de sortie pour les .class du projet
# BIN_DIR = bin/gamebook
# # Répertoire des tests
# TEST_DIR = src/test/java/gamebook
# # Répertoire de sortie pour les .class de tests
# TEST_BIN_DIR = bin/test
# # Fichier principal
# MAIN_CLASS = gamebook.Main

# # Fichiers JAR de JUnit et Hamcrest (à adapter selon ton install)
# JUNIT_JAR = /path/to/junit.jar
# HAMCREST_JAR = /path/to/hamcrest.jar

# # Règle par défaut
# all: compile

# # Compilation du projet
# compile:
# 	@echo "Compilation du projet..."
# 	mkdir -p $(BIN_DIR)
# 	find $(SRC_DIR) -name "*.java" > sources.txt
# 	javac -d $(BIN_DIR) @sources.txt
# 	rm sources.txt

# # Compilation des tests
# compile-tests:
# 	@echo "Compilation des tests..."
# 	mkdir -p $(TEST_BIN_DIR)
# 	find $(TEST_DIR) -name "*.java" > test_sources.txt
# 	javac -d $(TEST_BIN_DIR) -cp $(BIN_DIR):$(JUNIT_JAR):$(HAMCREST_JAR) @test_sources.txt
# 	rm test_sources.txt

# # Exécution du projet
# run: compile
# 	@echo "Exécution de l'application..."
# 	java -cp $(BIN_DIR) $(MAIN_CLASS)

# # Exécution des tests
# test: compile compile-tests
# 	@echo "Exécution des tests..."
# 	java -cp $(TEST_BIN_DIR):$(BIN_DIR):$(JUNIT_JAR):$(HAMCREST_JAR) org.junit.runner.JUnitCore gamebook.TestFileParser gamebook.TestGameController gamebook.TestHistory gamebook.TestStory

# # Nettoyage
# clean:
# 	@echo "Nettoyage des fichiers compilés..."
# 	rm -rf $(BIN_DIR)/*
# 	rm -rf $(TEST_BIN_DIR)/*



# Répertoire source (sans les tests)
SRC_DIR = src/main/java/gamebook
BIN_DIR = bin/gamebook
TEST_DIR = src/test/java/gamebook
TEST_BIN_DIR = bin/test
MAIN_CLASS = gamebook.Main

JUNIT_JAR = /path/to/junit.jar
HAMCREST_JAR = /path/to/hamcrest.jar

# Liste des fichiers sources
SRC_FILES := $(shell find $(SRC_DIR) -name "*.java")
CLASS_FILES := $(SRC_FILES:$(SRC_DIR)/%.java=$(BIN_DIR)/%.class)

# Règle par défaut
all: compile

# Compilation seulement si nécessaire
compile: $(CLASS_FILES)

# Comment compiler chaque .class à partir d’un .java
$(BIN_DIR)/%.class: $(SRC_DIR)/%.java
	@echo "Compilation de $<..."
	@mkdir -p $(dir $@)
	@javac -d $(BIN_DIR) $<

# Compilation des tests
compile-tests:
	@echo "Compilation des tests..."
	mkdir -p $(TEST_BIN_DIR)
	find $(TEST_DIR) -name "*.java" > test_sources.txt
	javac -d $(TEST_BIN_DIR) -cp $(BIN_DIR):$(JUNIT_JAR):$(HAMCREST_JAR) @test_sources.txt
	rm test_sources.txt

# Exécution du projet (sans recompilation inutile)
run: $(CLASS_FILES)
	@echo "Exécution de l'application..."
	java -cp $(BIN_DIR) $(MAIN_CLASS)

# Exécution des tests
test: compile compile-tests
	@echo "Exécution des tests..."
	java -cp $(TEST_BIN_DIR):$(BIN_DIR):$(JUNIT_JAR):$(HAMCREST_JAR) org.junit.runner.JUnitCore gamebook.TestFileParser gamebook.TestGameController gamebook.TestHistory gamebook.TestStory

# Nettoyage
clean:
	@echo "Nettoyage des fichiers compilés..."
	rm -rf $(BIN_DIR) $(TEST_BIN_DIR)
