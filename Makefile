JAVA=java
JAVAC=javac
JFLEX=$(JAVA) -jar jflex-full-1.8.2.jar
CUPJAR=./java-cup-11b.jar
CUP=$(JAVA) -jar $(CUPJAR)

BUILD = build
SRC   = $(wildcard ast/*.java typecheck/*.java) ScannerTest.java TypeCheckingTest.java

NETID = kxv220016
NAME  = ky-anh-vo
PKG   = project03-$(NETID)-$(NAME)

.PHONY: default all run print test submit clean

default: all

all: $(BUILD)/.compiled

# Type check one file. Usage: make run FILE=p3tests/fullValidProgram.as
run: all
	@$(JAVA) -cp $(BUILD):$(CUPJAR) TypeCheckingTest $(FILE)

# Pretty-print one file's AST (Project 2). Usage: make print FILE=tests/Phase2_full.txt
print: all
	@$(JAVA) -cp $(BUILD):$(CUPJAR) ScannerTest $(FILE)

# Type checks every p3tests/*.as and pretty-prints every tests/*.txt into results/.
test: all
	@mkdir -p results
	@for f in p3tests/*.as; do \
		out=results/$$(basename $$f .as)-output.txt; \
		$(JAVA) -cp $(BUILD):$(CUPJAR) TypeCheckingTest $$f > $$out; \
		printf '%-28s %s\n' "$$f" "$$(cat $$out)"; \
	done
	@for f in tests/*.txt; do \
		$(JAVA) -cp $(BUILD):$(CUPJAR) ScannerTest $$f > results/$$(basename $$f .txt)-output.txt; \
	done

submit: clean test
	tar -cJf $(PKG).tar.xz \
		tokens.jflex grammar.cup ast typecheck ScannerTest.java TypeCheckingTest.java Makefile README.md \
		*.jar tests/*.txt p3tests/*.as results
	@echo "Created $(PKG).tar.xz"

clean:
	rm -rf $(BUILD) results

$(BUILD)/parser.java: grammar.cup
	@mkdir -p $(@D)
	$(CUP) -interface -destdir $(@D) $<

$(BUILD)/Lexer.java: tokens.jflex
	@mkdir -p $(@D)
	$(JFLEX) --nobak -d $(@D) $<

$(BUILD)/.compiled: $(BUILD)/parser.java $(BUILD)/Lexer.java $(SRC)
	$(JAVAC) --release 11 -cp $(CUPJAR) -d $(@D) $(@D)/parser.java $(@D)/sym.java $(@D)/Lexer.java $(SRC)
	@touch $@

.PRECIOUS: $(BUILD)/parser.java $(BUILD)/Lexer.java
