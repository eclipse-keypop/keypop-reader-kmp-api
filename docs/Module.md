# Module Keypop Reader KMP API

Kotlin Multiplatform transcription of the **Terminal Reader API** specification proposed by the
[Calypso Networks Association](https://calypsonet.org/), part of the [Keypop](https://keypop.org/) open-source
project hosted by the [Eclipse Foundation](https://www.eclipse.org/).

This API drives card readers: it exposes the readers available in the execution environment, observes the cards
that come and go, and orchestrates the card selection scenarios that decide which card is to be used and how. It
declares no behaviour and carries no platform-specific code — everything lives in the common source set.

The [UML class diagram of the specification](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#sec_class_diagram) gives the overall picture; the
signatures below give the Kotlin one.

## Reading this documentation

Each type carries a link to its **normative definition** in the specification, and nothing more. The descriptions
are deliberately not duplicated here: the specification is the reference, and a copy would age silently as the
specification is corrected.

Those links target the `latest-3.0` alias of the published specification, which always resolves to the latest patch
of that minor version: this library and the specification share their major and minor version, each advancing its
own patch level.

- [Specification of the Terminal Reader API](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/)
- [All Terminal API specifications](https://docs.terminal-api.calypsonet.org/)

## Structure

The five packages follow the logical namespaces of the specification: `reader` holds the entry points and the
reader abstractions, `reader.spi` the contract the application implements to be notified, `reader.selection` the
selection managers, selectors and results, `reader.selection.spi` the contracts a card extension plugs into the
selection with, and `reader.transaction.spi` the transaction managers those extensions expose.

## Platforms

Published for the **JVM** — which also serves Android, the artifact being a Java 8 jar — and for **iOS**
(`iosArm64`, `iosSimulatorArm64`, `iosX64`).
