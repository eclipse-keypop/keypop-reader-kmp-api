/* **************************************************************************************
 * Copyright (c) 2026 Calypso Networks Association https://calypsonet.org/
 *
 * See the NOTICE file(s) distributed with this work for additional information
 * regarding copyright ownership.
 *
 * This program and the accompanying materials are made available under the terms of the
 * MIT License which is available at https://opensource.org/licenses/MIT
 *
 * SPDX-License-Identifier: MIT
 ************************************************************************************** */
package org.eclipse.keypop.reader.selection

/**
 * [Normative definition -- Terminal Reader API 3.0, File Control
 * Information](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_FileControlInformation)
 *
 * @since 3.0.0
 */
public enum class FileControlInformation {
  /**
   * [Normative definition -- Terminal Reader API 3.0, File Control Information, row
   * `FCI`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_FileControlInformation)
   *
   * @since 3.0.0
   */
  FCI,
  /**
   * [Normative definition -- Terminal Reader API 3.0, File Control Information, row
   * `FCP`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_FileControlInformation)
   *
   * @since 3.0.0
   */
  FCP,
  /**
   * [Normative definition -- Terminal Reader API 3.0, File Control Information, row
   * `FMD`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_FileControlInformation)
   *
   * @since 3.0.0
   */
  FMD,
  /**
   * [Normative definition -- Terminal Reader API 3.0, File Control Information, row
   * `NO_RESPONSE`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_FileControlInformation)
   *
   * @since 3.0.0
   */
  NO_RESPONSE
}
