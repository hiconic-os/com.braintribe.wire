// ============================================================================
// Copyright BRAINTRIBE TECHNOLOGY GMBH, Austria, 2002-2026
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.
// ============================================================================
package com.braintribe.wire.test.compile;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.Test;

import com.braintribe.wire.api.context.WireContext;
import com.braintribe.wire.impl.compile.ManagedSpaceEnrichmentMode;
import com.braintribe.wire.impl.context.WireContextBuilderImpl;
import com.braintribe.wire.test.compile.primitive.PrimitiveParameters;
import com.braintribe.wire.test.compile.primitive.wire.contract.PrimitiveParametersContract;

public class ClassFilePrimitiveParametersTest {
	@Test
	public void boxesPrimitiveParametersAndUsesCorrectSlots() {
		WireContextBuilderImpl<PrimitiveParametersContract> builder = new WireContextBuilderImpl<>(PrimitiveParametersContract.class);
		builder.managedSpaceEnrichmentMode(ManagedSpaceEnrichmentMode.classFile);
		builder.bindContracts("com.braintribe.wire.test.compile.primitive.wire");

		try (WireContext<PrimitiveParametersContract> context = builder.build()) {
			PrimitiveParametersContract contract = context.contract();
			PrimitiveParameters value = contract.narrow(true, (byte) 2, (short) 3, '4');

			assertThat(value.values()).containsExactly(true, (byte) 2, (short) 3, '4');
			assertThat(contract.narrow(true, (byte) 2, (short) 3, '4')).isSameAs(value);
			assertThat(contract.narrow(false, (byte) 2, (short) 3, '4')).isNotSameAs(value);
			assertThat(contract.numeric(5, 6.0f).values()).containsExactly(5, 6.0f);
			assertThat(contract.longThenReference(7L, "eight").values()).containsExactly(7L, "eight");
			assertThat(contract.doubleThenReference(9.0d, "ten").values()).containsExactly(9.0d, "ten");
		}
	}
}
