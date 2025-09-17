# Makefile for compiling and running Service.java with Maven

# Variables
MVN = mvn

.PHONY: all clean compile run

all: clean compile run

clean:
	$(MVN) clean

compile:
	$(MVN) compile

run:
	$(MVN) exec:java -Dexec.mainClass="service.Service"

