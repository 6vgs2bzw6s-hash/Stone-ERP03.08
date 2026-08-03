# Platform SDK Versioning

Platform SDK modules follow [Semantic Versioning 2.0.0](https://semver.org/).

## Release rules

- **Major**: a binary, source, or behavioral change that requires a consumer migration; removal or relocation of public API; a change to an allowed dependency boundary.
- **Minor**: backward-compatible public API or capability additions.
- **Patch**: backward-compatible bug fixes, documentation corrections, or internal changes that do not alter the public contract.

## Compatibility rules

- Each platform module is versioned and evaluated independently, even when released together.
- Public API comprises exported types and documented configuration contracts; package-private and explicitly internal implementation are not public API.
- A breaking change requires migration notes and, where feasible, a deprecation period in the prior minor release.
- Dependency upgrades that change a consumer-visible contract follow the same major/minor/patch assessment.
- Pre-release versions use standard SemVer qualifiers such as `-alpha.1`, `-beta.1`, or `-rc.1`.

Until modules are published externally, repository versions remain development versions; this policy governs their future published artifacts.
