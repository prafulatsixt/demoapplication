run:
	./gradlew bootRun

build:
	./gradlew clean build

download:
	./gradlew build --refresh-dependencies

refresh:
	./gradlew clean build --refresh-dependencies
