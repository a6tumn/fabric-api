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

package net.fabricmc.fabric.api.client.rendering.v1.level;

import com.mojang.renderpearl.api.commands.RenderPass;
import org.jspecify.annotations.Nullable;

import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.client.renderer.state.level.WeatherRenderState;
import net.minecraft.world.phys.Vec3;

public interface CustomWeatherRenderer {
	void prepare(LevelRenderState levelRenderState, Vec3 camPos, WeatherRenderState weatherRenderState);

	boolean render(LevelRenderState levelRenderState, WeatherRenderState weatherRenderState, RenderPass renderPass, @Nullable OitStage oitStage);
}
