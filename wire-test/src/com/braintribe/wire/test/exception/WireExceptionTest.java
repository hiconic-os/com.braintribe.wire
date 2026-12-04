// ============================================================================
// Copyright BRAINTRIBE TECHNOLOGY GMBH, Austria, 2002-2022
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
package com.braintribe.wire.test.exception;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.Test;

import com.braintribe.wire.api.Wire;
import com.braintribe.wire.api.context.WireContext;
import com.braintribe.wire.api.context.WireExceptionContext;
import com.braintribe.wire.impl.compile.ManagedSpaceEnrichmentMode;
import com.braintribe.wire.impl.context.WireContextBuilderImpl;
import com.braintribe.wire.test.exception.wire.ExceptionTestWireModule;
import com.braintribe.wire.test.exception.wire.contract.ExceptionTestContract;

public class WireExceptionTest {
	@Test
	public void transformsAndContextualizesFailuresWithBothBackends() {
		assertFailureTransformation(ManagedSpaceEnrichmentMode.asm);
		assertFailureTransformation(ManagedSpaceEnrichmentMode.classFile);
	}

	private static void assertFailureTransformation(ManagedSpaceEnrichmentMode mode) {
		RuntimeException translated = new RuntimeException("translated");
		WireContextBuilderImpl<ExceptionTestContract> builder = new WireContextBuilderImpl<>(ExceptionTestContract.class);
		builder.managedSpaceEnrichmentMode(mode);
		builder.bindContracts(ExceptionTestWireModule.class.getPackage().getName());
		builder.exceptionTransformer((failure, path) -> {
			assertThat(failure).isInstanceOf(IllegalStateException.class);
			assertThat(path.toString()).contains("#erroneousInstance");
			return translated;
		});

		try (WireContext<ExceptionTestContract> context = builder.build()) {
			assertThatThrownBy(context.contract()::erroneousInstance).isSameAs(translated);
			WireExceptionContext failureContext = WireExceptionContext.find(translated);
			assertThat(failureContext).isNotNull();
			assertThat(failureContext.path().toString()).contains("#erroneousInstance");
		}
	}

	@Test
	public void testException() throws Exception {
		
		try (WireContext<ExceptionTestContract> context = Wire.context(ExceptionTestWireModule.INSTANCE)) {
			ExceptionTestContract contract = context.contract();

			try {
				System.out.println(contract.erroneousInstance());
			}
			catch (IllegalStateException e) {
				System.out.println("expected exception");
			}
			
			try {
				System.out.println(contract.erroneousInstance());
			}
			catch (IllegalStateException e) {
				System.out.println("expected exception");
			}

			try {
				System.out.println(contract.erroneousInstance());
			}
			catch (IllegalStateException e) {
				System.out.println("expected exception");
			}
			
		}
		
	}
}
