.PHONY: build run clean

build:
	javac -d target/classes $(shell find src/main/java -name '*.java')

clean:
	rm -rf target/classes/

test:
	cd src/test/java && pytest .

run:
	java -cp target/classes:target/lib/* com.company.system.Main