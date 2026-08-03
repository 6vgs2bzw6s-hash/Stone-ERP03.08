package com.stoneerp.platform.testing.architecture;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.junit.ImportOption;
import com.tngtech.archunit.lang.ArchRule;

/** Enforces the allowed production-module dependencies of the Platform SDK. */
@AnalyzeClasses(
        packages = "com.stoneerp.platform",
        importOptions = ImportOption.DoNotIncludeTests.class)
class PlatformModuleDependencyArchitectureTest {

    private static final String CORE = "..platform.core..";
    private static final String COMMON = "..platform.common..";
    private static final String EVENTS = "..platform.events..";
    private static final String SECURITY = "..platform.security..";
    private static final String VALIDATION = "..platform.validation..";
    private static final String AUDIT = "..platform.audit..";
    private static final String LOGGING = "..platform.logging..";
    private static final String OBSERVABILITY = "..platform.observability..";
    private static final String TESTING = "..platform.testing..";

    @ArchTest
    static final ArchRule core_is_independent = noClasses()
            .that().resideInAPackage(CORE)
            .should().dependOnClassesThat().resideInAnyPackage(
                    COMMON, EVENTS, SECURITY, VALIDATION, AUDIT, LOGGING, OBSERVABILITY, TESTING);

    @ArchTest
    static final ArchRule common_depends_only_on_core = noClasses()
            .that().resideInAPackage(COMMON)
            .should().dependOnClassesThat().resideInAnyPackage(
                    EVENTS, SECURITY, VALIDATION, AUDIT, LOGGING, OBSERVABILITY, TESTING);

    @ArchTest
    static final ArchRule events_depends_only_on_core_and_common = noClasses()
            .that().resideInAPackage(EVENTS)
            .should().dependOnClassesThat().resideInAnyPackage(
                    SECURITY, VALIDATION, AUDIT, LOGGING, OBSERVABILITY, TESTING);

    @ArchTest
    static final ArchRule security_depends_only_on_core_and_common = noClasses()
            .that().resideInAPackage(SECURITY)
            .should().dependOnClassesThat().resideInAnyPackage(
                    EVENTS, VALIDATION, AUDIT, LOGGING, OBSERVABILITY, TESTING);

    @ArchTest
    static final ArchRule validation_depends_only_on_core_and_common = noClasses()
            .that().resideInAPackage(VALIDATION)
            .should().dependOnClassesThat().resideInAnyPackage(
                    EVENTS, SECURITY, AUDIT, LOGGING, OBSERVABILITY, TESTING);

    @ArchTest
    static final ArchRule audit_depends_only_on_core_common_and_events = noClasses()
            .that().resideInAPackage(AUDIT)
            .should().dependOnClassesThat().resideInAnyPackage(
                    SECURITY, VALIDATION, LOGGING, OBSERVABILITY, TESTING);

    @ArchTest
    static final ArchRule logging_depends_only_on_core_and_common = noClasses()
            .that().resideInAPackage(LOGGING)
            .should().dependOnClassesThat().resideInAnyPackage(
                    EVENTS, SECURITY, VALIDATION, AUDIT, OBSERVABILITY, TESTING);

    @ArchTest
    static final ArchRule observability_depends_only_on_core_common_and_logging = noClasses()
            .that().resideInAPackage(OBSERVABILITY)
            .should().dependOnClassesThat().resideInAnyPackage(
                    EVENTS, SECURITY, VALIDATION, AUDIT, TESTING);

    @ArchTest
    static final ArchRule production_modules_never_depend_on_testing = noClasses()
            .that().resideOutsideOfPackage(TESTING)
            .should().dependOnClassesThat().resideInAPackage(TESTING);
}
