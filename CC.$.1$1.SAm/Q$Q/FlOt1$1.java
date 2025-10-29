package CC.$.Q$Q;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;

//import CC.$.Q$Q_LMNt.Flot$Q;
//import CC.$.Q$Q_LMNt.Q$Flot;
import java.util.Collection;

public interface FlOt1$1 //extends
//	Flot$Q,
//	Q$Flot
{
//	Clas_Rap Class=Init_StRt_Nd(Flot1$1.class,
//		Clas_Rap.class
//	);/*Dep ?done*/

	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	float FlOt1$1(float In);
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default void FlOtg1$1(
			float[] From,
			float[] To)
		{
			for(int IndX=0;
				IndX<From.length;
				IndX+=1)
			{
				To[IndX]=(FlOt1$1(
				From[IndX]));
			}
		}
			@Lin_DclAr @Neds_Ovrid(NEds=No)
			default float[] FlOtg1$1(
				float... In)
			{
				float[] Out=new float[In.length];
				FlOtg1$1(In,Out);

				return Out;
			}
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default void FlOtg1$1(
			Iterable<Float> From,
			Collection<Float> To)
		{
			for(float In:From)
			{To.add(FlOt1$1(In));}
		}
}