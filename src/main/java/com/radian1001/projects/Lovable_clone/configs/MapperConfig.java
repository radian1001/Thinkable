//package com.radian1001.projects.Lovable_clone.configs;
//
//import org.springframework.context.annotation.Configuration;
//
///**
// * Central configuration for object mapping using MapStruct.
// *
// * Why this class exists:
// * It serves as a marker configuration class for MapStruct.
// * MapStruct with componentModel = "spring" automatically generates Spring beans
// * for all @Mapper interfaces in this package.
// *
// * Where it is used:
// * Spring loads it automatically during startup, and service implementations
// * can inject mappers for DTO/entity conversion.
// *
// * Note:
// * MapStruct generates implementations at compile time via annotation processors.
// * Each @Mapper(componentModel = "spring") interface creates a Spring-managed bean.
// */
//@Configuration
//public class MapperConfig {
//    // Configuration marker - MapStruct will auto-generate beans for @Mapper interfaces
//}
