#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:dynamictransforms.glsl>

uniform sampler2D Sampler0;

layout(location = 2) in vec2 texCoord0;
layout(location = 3) in vec4 vertexColor;

layout(location = 0) out vec4 fragColor;

// sunlit gas over an airless moon: added to what is behind it, and no fog, so it shows from far away
void main() {
    fragColor = texture(Sampler0, texCoord0) * vertexColor * ColorModulator;
}
