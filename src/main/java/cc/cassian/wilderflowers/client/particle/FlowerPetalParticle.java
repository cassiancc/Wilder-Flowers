package cc.cassian.wilderflowers.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

public class FlowerPetalParticle extends SingleQuadParticle {
    protected FlowerPetalParticle(final ClientLevel level, final double x, final double y, final double z, final TextureAtlasSprite sprite, final float sideAcceleration, final float scale) {
        super(level, x, y, z, sprite);
		float size = scale * (this.random.nextBoolean() ? 0.05F : 0.075F);
        this.setSize(size, size);
        this.friction = 1.0F;
        float particleRandom = this.random.nextFloat();
        this.xaFlowScale = Math.cos(Math.toRadians(particleRandom * 60.0F)) * (double) sideAcceleration;
        this.zaFlowScale = Math.sin(Math.toRadians(particleRandom * 60.0F)) * (double) sideAcceleration;
		this.lifetime = 100 + this.random.nextInt(20);
        this.gravity = 0.01F;
        this.yd = -0.08F;
        this.xd = (-0.5 + this.random.nextFloat()) / 10;
        this.zd = (-0.5 + this.random.nextFloat()) / 10;
        this.quadSize = 0.2F;
    }

    private static final float ACCELERATION_SCALE = 0.0025F;
    private static final int INITIAL_LIFETIME = 120;
    private static final int CURVE_ENDPOINT_TIME = 300;
	private final double xaFlowScale;
    private final double zaFlowScale;

	public SingleQuadParticle.Layer getLayer() {
        return Layer.OPAQUE;
    }

    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (this.lifetime-- <= 0) {
            this.remove();
        }

        if (!this.removed) {
            // Add slight movement wandering
            this.xd = Mth.clamp(this.xd + this.random.nextFloat() / 1000.0F * (this.random.nextBoolean() ? 1 : -1), -0.05F, 0.05F);
            this.zd = Mth.clamp(this.zd + this.random.nextFloat() / 1000.0F * (this.random.nextBoolean() ? 1 : -1), -0.05F, 0.05F);
            
            float aliveTicks = (float)(300 - this.lifetime);
            float relativeAge = Math.min(aliveTicks / 300.0F, 1.0F);
            double xa = 0.0F;
            double za = 0.0F;
            // flow/float away
			xa += this.xaFlowScale * Math.pow(relativeAge, 1.25F);
			za += this.zaFlowScale * Math.pow(relativeAge, 1.25F);

			this.xd += xa * (double)ACCELERATION_SCALE;
            this.zd += za * (double)ACCELERATION_SCALE;
            this.yd -= this.gravity;
			this.oRoll = this.roll;
            this.roll =0;
            this.move(this.xd, this.yd, this.zd);
            if (this.lifetime < (INITIAL_LIFETIME-1) && (this.xd == (double)0.0F || this.zd == (double)0.0F)) {
                this.remove();
            }

            if (!this.removed) {
                this.xd *= this.friction;
                this.yd *= this.friction;
                this.zd *= this.friction;
            }
        }
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(final SpriteSet sprites) {
            this.sprites = sprites;
        }

        public Particle createParticle(final SimpleParticleType options, final ClientLevel level, final double x, final double y, final double z, final double xAux, final double yAux, final double zAux, final RandomSource random) {
            return new FlowerPetalParticle(level, x, y, z, this.sprites.get(random), 2.0F, 0.5F);
        }
    }
}