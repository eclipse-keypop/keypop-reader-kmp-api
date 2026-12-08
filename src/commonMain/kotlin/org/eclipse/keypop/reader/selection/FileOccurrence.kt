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
 * [Normative definition -- Terminal Reader API 3.0, File
 * Occurrence](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_FileOccurrence)
 *
 * @since 3.0.0
 */
public enum class FileOccurrence {
  /**
   * [Normative definition -- Terminal Reader API 3.0, File Occurrence, row
   * `FIRST`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_FileOccurrence)
   *
   * @since 3.0.0
   */
  FIRST,
  /**
   * [Normative definition -- Terminal Reader API 3.0, File Occurrence, row
   * `LAST`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_FileOccurrence)
   *
   * @since 3.0.0
   */
  LAST,
  /**
   * [Normative definition -- Terminal Reader API 3.0, File Occurrence, row
   * `NEXT`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_FileOccurrence)
   *
   * @since 3.0.0
   */
  NEXT,
  /**
   * [Normative definition -- Terminal Reader API 3.0, File Occurrence, row
   * `PREVIOUS`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_FileOccurrence)
   *
   * @since 3.0.0
   */
  PREVIOUS
}
