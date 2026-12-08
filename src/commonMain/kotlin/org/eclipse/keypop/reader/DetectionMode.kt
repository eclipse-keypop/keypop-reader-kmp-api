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
package org.eclipse.keypop.reader

/**
 * [Normative definition -- Terminal Reader API 3.0, Detection
 * Mode](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_DetectionMode)
 *
 * @since 3.0.0
 */
public enum class DetectionMode {
  /**
   * [Normative definition -- Terminal Reader API 3.0, Detection Mode, row
   * `REPEATING`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_DetectionMode)
   *
   * @since 3.0.0
   */
  REPEATING,
  /**
   * [Normative definition -- Terminal Reader API 3.0, Detection Mode, row
   * `SINGLE_SHOT`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_DetectionMode)
   *
   * @since 3.0.0
   */
  SINGLE_SHOT
}
