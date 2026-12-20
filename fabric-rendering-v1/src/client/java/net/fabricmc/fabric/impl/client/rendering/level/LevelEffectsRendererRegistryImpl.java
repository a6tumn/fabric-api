/*
 * Copyright (c) 2016, 2017, 2018, 2019 FabricMC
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
 */

package net.fabricmc.fabric.impl.client.rendering.level;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;

import org.jspecify.annotations.Nullable;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

import net.fabricmc.fabric.api.client.rendering.v1.level.CustomCloudRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.level.CustomSkyRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.level.CustomWeatherRenderer;

public final class LevelEffectsRendererRegistryImpl {
	private static final Map<ResourceKey<Level>, CustomSkyRenderer> SKY_RENDERERS = new IdentityHashMap<>();
	private static final Map<ResourceKey<Level>, CustomCloudRenderer> CLOUD_RENDERERS = new IdentityHashMap<>();
	private static final Map<ResourceKey<Level>, CustomWeatherRenderer> WEATHER_RENDERERS = new IdentityHashMap<>();

	public static void registerSkyRenderer(ResourceKey<Level> levelKey, CustomSkyRenderer renderer) {
		Objects.requireNonNull(levelKey);
		Objects.requireNonNull(renderer);
		SKY_RENDERERS.putIfAbsent(levelKey, renderer);
	}

	public static void registerCloudRenderer(ResourceKey<Level> levelKey, CustomCloudRenderer renderer) {
		Objects.requireNonNull(levelKey);
		Objects.requireNonNull(renderer);
		CLOUD_RENDERERS.putIfAbsent(levelKey, renderer);
	}

	public static void registerWeatherRenderer(ResourceKey<Level> levelKey, CustomWeatherRenderer renderer) {
		Objects.requireNonNull(levelKey);
		Objects.requireNonNull(renderer);
		WEATHER_RENDERERS.putIfAbsent(levelKey, renderer);
	}

	public static @Nullable CustomSkyRenderer getSkyRenderer(ResourceKey<Level> levelKey) {
		return SKY_RENDERERS.get(levelKey);
	}

	public static @Nullable CustomCloudRenderer getCloudRenderer(ResourceKey<Level> levelKey) {
		return CLOUD_RENDERERS.get(levelKey);
	}

	public static @Nullable CustomWeatherRenderer getWeatherRenderer(ResourceKey<Level> levelKey) {
		return WEATHER_RENDERERS.get(levelKey);
	}

	private LevelEffectsRendererRegistryImpl() {
	}
}
