// ============================================================================
// Copyright BRAINTRIBE TECHNOLOGY GMBH, Austria, 2002-2022
// Licensed under the Apache License, Version 2.0
// ============================================================================
package com.braintribe.wire.api.context;

/** Allows a host framework to translate failures while they still carry their managed-bean creation path. */
@FunctionalInterface
public interface WireExceptionTransformer {
	Throwable transform(Throwable failure, InstancePath path);
}
