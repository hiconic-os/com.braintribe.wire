// ============================================================================
// Copyright BRAINTRIBE TECHNOLOGY GMBH, Austria, 2002-2022
// Licensed under the Apache License, Version 2.0
// ============================================================================
package com.braintribe.wire.impl.context;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.StringJoiner;

import com.braintribe.wire.api.context.InstancePath;
import com.braintribe.wire.api.scope.InstanceHolder;

final class ListInstancePath implements InstancePath {
	private final List<InstanceHolder> holders;

	ListInstancePath(Iterable<InstanceHolder> path) {
		holders = new ArrayList<>();
		path.forEach(holders::add);
	}

	@Override public int length() { return holders.size(); }
	@Override public InstanceHolder lastElement() { return holders.isEmpty() ? null : holders.get(holders.size() - 1); }
	@Override public InstanceHolder firstElement() { return holders.isEmpty() ? null : holders.get(0); }
	@Override public boolean isEmpty() { return holders.isEmpty(); }
	@Override public Iterator<InstanceHolder> iterator() { return holders.iterator(); }
	@Override public Iterator<InstanceHolder> descendingIterator() {
		List<InstanceHolder> reversed = new ArrayList<>(holders);
		Collections.reverse(reversed);
		return reversed.iterator();
	}

	@Override
	public String toString() {
		StringJoiner joiner = new StringJoiner(" -> ");
		for (InstanceHolder holder : holders)
			joiner.add(holder.space().getClass().getName() + "#" + holder.name());
		return joiner.toString();
	}
}
