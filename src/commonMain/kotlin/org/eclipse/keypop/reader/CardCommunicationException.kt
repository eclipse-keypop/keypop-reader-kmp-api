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

import kotlin.jvm.JvmOverloads

/**
 * [Normative definition -- Terminal Reader API 3.0, Card
 * Communication](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_CardCommunication)
 *
 * @since 3.0.0
 */
public open class CardCommunicationException
@JvmOverloads
constructor(message: String, cause: Throwable? = null) : TerminalApiException(message, cause)
