
# # Répertoires
# SRC_ROOT = src/main/java
# SRC_DIR = $(SRC_ROOT)/gamebook
# BIN_DIR = bin
# TEST_DIR = src/test/java/gamebook
# TEST_BIN_DIR = bin/test
# MAIN_CLASS = gamebook.Main

# JUNIT_JAR = /path/to/junit.jar
# HAMCREST_JAR = /path/to/hamcrest.jar

# # Tous les fichiers source Java
# SRC_FILES := $(shell find $(SRC_ROOT) -name "*.java")

# # Fichier indicateur de compilation réussie
# COMPILE_STAMP = $(BIN_DIR)/.compiled.stamp

# # Règle par défaut
# all: compile

# # Compilation seulement si nécessaire
# compile: $(COMPILE_STAMP)

# $(COMPILE_STAMP): $(SRC_FILES)
# 	@echo "Compilation des sources..."
# 	@mkdir -p $(BIN_DIR)
# 	@javac -d $(BIN_DIR) $(SRC_FILES)
# 	@touch $@

# # Compilation des tests
# compile-tests:
# 	@echo "Compilation des tests..."
# 	@mkdir -p $(TEST_BIN_DIR)
# 	@find $(TEST_DIR) -name "*.java" > test_sources.txt
# 	@javac -d $(TEST_BIN_DIR) -cp $(BIN_DIR):$(JUNIT_JAR):$(HAMCREST_JAR) @test_sources.txt
# 	@rm test_sources.txt

# # Exécution du projet (pas de recompilation forcée)
# run: $(COMPILE_STAMP)
# 	@echo "Exécution de l'application..."
# 	@java -cp $(BIN_DIR) $(MAIN_CLASS)

# # Exécution des tests
# test: compile compile-tests
# 	@echo "Exécution des tests..."
# 	@java -cp $(TEST_BIN_DIR):$(BIN_DIR):$(JUNIT_JAR):$(HAMCREST_JAR) org.junit.runner.JUnitCore gamebook.TestFileParser gamebook.TestGameController gamebook.TestHistory gamebook.TestStory

# # Nettoyage
# clean:
# 	@echo "Nettoyage des fichiers compilés..."
# 	@rm -rf $(BIN_DIR) $(TEST_BIN_DIR)

# Variables
GRADLE = ./gradlew

# Tâches principales
.PHONY: all build run clean test jar montefiore run-jar rebuild-jar test-all test-deprecated help

all: build

build:
	$(GRADLE) build

run:
	$(GRADLE) run --console=plain -q

test:
	$(GRADLE) test

jar:
	$(GRADLE) montefiore

clean:
	$(GRADLE) clean

# Pour exécuter directement le jar renommé (si montefiore a été appelé)
run-jar:
	java -jar GameBookEditor.jar

# Pour forcer la régénération du jar avec le nom personnalisé
rebuild-jar:
	$(GRADLE) clean montefiore

# Ouvre le rapport de test HTML dans le navigateur
test-report:
	open build/reports/tests/test/index.html

test-all:
	$(GRADLE) test
	open build/reports/tests/test/index.html

# Pour afficher les avertissements de dépréciation
test-deprecated:
	$(GRADLE) build --warning-mode all

# Affiche les commandes disponibles et leur utilisation
help:
	@echo "Available commands:"
	@echo "  all            - Builds the project (default target)"
	@echo "  build          - Runs the build task"
	@echo "  run            - Runs the project"
	@echo "  clean          - Cleans the project"
	@echo "  test           - Runs the tests"
	@echo "  jar            - Creates the jar file"
	@echo "  run-jar        - Runs the jar file after 'montefiore'"
	@echo "  rebuild-jar    - Forces regeneration of the jar"
	@echo "  test-report    - Opens the HTML test report"
	@echo "  test-all       - Runs all tests and opens the HTML report"
	@echo "  test-deprecated - Runs the build and shows deprecation warnings"
	@echo "  help           - Displays this help message"
