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


import walkingkooka.reflect.PublicClassTesting;
import walkingkooka.tree.json.marshall.JsonNodeMarshallUnmarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeMarshallerUnmarshallerTesting;

import java.util.Optional;

/**
 * Mixin interface for testing {@link HateosResource}
 */
public interface HateosResourceTesting2<H extends HateosResource<I>, I, C extends JsonNodeMarshallUnmarshallContext> extends HateosResourceTesting,
    JsonNodeMarshallerUnmarshallerTesting<H, JsonNodeMarshallUnmarshallContext>,
    PublicClassTesting<H> {

    default void hateosLinkIdAndCheck(final String expected) {
        this.hateosLinkIdAndCheck(this.createHateosResource(), expected);
    }

    default void idAndCheck(final Optional<I> expected) {
        this.idAndCheck(
            this.createHateosResource(),
            expected
        );
    }

    H createHateosResource();

    @Override
    default H createJsonNodeMarshallingValue() {
        return this.createHateosResource();
    }

    @Override
    default Class<H> jsonNodeMarshallingValueType() {
        return this.type();
    }
}
