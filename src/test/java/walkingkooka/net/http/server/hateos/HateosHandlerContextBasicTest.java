/*
 * Copyright 2019 Miroslav Pokorny (github.com/mP1)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */

package walkingkooka.net.http.server.hateos;

import org.junit.jupiter.api.Test;
import walkingkooka.ToStringTesting;

import static org.junit.jupiter.api.Assertions.assertThrows;

public final class HateosHandlerContextBasicTest implements HateosHandlerContextTesting2<HateosHandlerContextBasic>,
    ToStringTesting {

    @Test
    public void testWithNullBinaryTextContextFails() {
        assertThrows(
            NullPointerException.class,
            () -> HateosHandlerContextBasic.with(
                null,
                ETAG_COMPUTER,
                JSON_NODE_MARSHALL_UNMARSHALL_CONTEXT,
                LOGGING_CONTEXT
            )
        );
    }

    @Test
    public void testWithNullETagComputerFails() {
        assertThrows(
            NullPointerException.class,
            () -> HateosHandlerContextBasic.with(
                BINARY_TEXT_CONTEXT,
                null,
                JSON_NODE_MARSHALL_UNMARSHALL_CONTEXT,
                LOGGING_CONTEXT
            )
        );
    }

    @Test
    public void testWithNullJsonNodeUnmarshallContextFails() {
        assertThrows(
            NullPointerException.class,
            () -> HateosHandlerContextBasic.with(
                BINARY_TEXT_CONTEXT,
                ETAG_COMPUTER,
                null,
                LOGGING_CONTEXT
            )
        );
    }

    @Test
    public void testWithNullLoggingContextFails() {
        assertThrows(
            NullPointerException.class,
            () -> HateosHandlerContextBasic.with(
                BINARY_TEXT_CONTEXT,
                ETAG_COMPUTER,
                JSON_NODE_MARSHALL_UNMARSHALL_CONTEXT,
                null
            )
        );
    }

    @Override
    public HateosHandlerContextBasic createContext() {
        return HateosHandlerContextBasic.with(
            BINARY_TEXT_CONTEXT,
            ETAG_COMPUTER,
            JSON_NODE_MARSHALL_UNMARSHALL_CONTEXT,
            LOGGING_CONTEXT
        );
    }

    // toString.........................................................................................................

    @Test
    public void testToString() {
        this.toStringAndCheck(
            this.createContext(),
            "jsonNodeMarshallUnmarshallContext=[absolute-url, add-expression, and-expression, audit-info, big-decimal, big-integer, binary, boolean, boolean-list, byte, call-expression, character, charset, class, collection, csv-string-list, currency, currency-code, currency-code-set, currency-exchange, currency-exchange-set, currency-list, currency-value, data-url, date-time-symbols, date-time-symbols-list, decimal-number-symbols, decimal-number-symbols-list, divide-expression, double, e-tag-list, email-address, environment, environment-value-name, environment-value-name-set, equals-expression, expression-function-name, expression-function-parameter, expression-function-parameter-name, expression-number, expression-number-kind, float, greater-than-equals-expression, greater-than-expression, http-request, http-response, indentation, int, java.lang.Boolean, java.lang.Byte, java.lang.Character, java.la loggingContext=NONE nul"
        );
    }

    // class............................................................................................................

    @Override
    public Class<HateosHandlerContextBasic> type() {
        return HateosHandlerContextBasic.class;
    }

    @Override
    public void testTypeNaming() {
        throw new UnsupportedOperationException();
    }
}
