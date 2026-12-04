// ============================================================================
// Copyright BRAINTRIBE TECHNOLOGY GMBH, Austria, 2002-2022
// Licensed under the Apache License, Version 2.0
// ============================================================================
package com.braintribe.wire.api.context;

/** Stackless, suppressed context attached to a failure originating while a managed bean was being created. */
public final class WireExceptionContext extends RuntimeException {
	private static final long serialVersionUID = 1L;
	private final InstancePath path;

	public WireExceptionContext(InstancePath path) {
		super("Wire bean path: " + path, null, false, false);
		this.path = path;
	}

	public InstancePath path() {
		return path;
	}

	public static WireExceptionContext find(Throwable failure) {
		for (Throwable suppressed : failure.getSuppressed())
			if (suppressed instanceof WireExceptionContext)
				return (WireExceptionContext) suppressed;
		return null;
	}
}
