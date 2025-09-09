plugins {
    id("org.springframework.boot") version "3.2.0"
    id("io.spring.dependency-management") version "1.1.4"
    kotlin("jvm") version "2.1.10"
    kotlin("plugin.spring") version "2.1.10"

}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter")
    implementation("org.springframework.boot:spring-boot-starter-logging")

    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    testImplementation(kotlin("test"))
    implementation("org.springframework.kafka:spring-kafka") //스프링 환경에서 카프카 사용
    implementation("io.temporal:temporal-sdk:1.20.1") //클라이언트 sdk 워크플로우 정의 실행 에러 핸들링 기능 제공
    implementation("io.temporal:temporal-spring-boot-starter-alpha:1.20.1") //Temporal을 spring boot와 통합
    //빈 설정 자동화, 원크 플로우 등록을 과정 간략화

    implementation("com.fasterxml.jackson.core:jackson-databind")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")
    //java8 이상에서 제공되는 날짜나 시간 api를 처라할 수 있게 지원
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(17)
}