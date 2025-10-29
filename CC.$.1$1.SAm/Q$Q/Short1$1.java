package CC.$.Q$Q;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;

//import CC.$.Q$Q_LMNt.Q$Short;
//import CC.$.Q$Q_LMNt.Short$Q;
import java.util.Collection;

public interface Short1$1 //extends
//	Short$Q,
//	Q$Short
{
	/*
	Clas_Rap Class=Init_StRt_Nd(Short1$1.class,
		Clas_Rap.class);
	/*Dep ?done*/

	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	short Short1$1(short In);
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default void Shortg1$1(
			short[] From,
			short[] To)
		{
			for(int IndX=0;
				IndX<From.length;
				IndX+=1)
			{
				To[IndX]=(Short1$1(
				From[IndX]));
			}
		}
			@Lin_DclAr @Neds_Ovrid(NEds=No)
			default short[] Shortg1$1(
				short... In)
			{
				short[] Out=new short[In.length];

				Shortg1$1(In,Out);

				return Out;
			}
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default void Shortg1$1(
			Iterable<Short> From,
			Collection<Short> To)
		{
			for(short In:From)
			{To.add(Short1$1(In));}
		}
}