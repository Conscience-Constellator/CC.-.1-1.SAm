package CC.$.Q$Q;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;

//import CC.$.Q$Q_LMNt.Long$Q;
//import CC.$.Q$Q_LMNt.Q$Long;
import java.util.Collection;

public interface Long1$1 //extends
//	Long$Q,
//	Q$Long
{
	/*
	Clas_Rap Class=Init_StRt_Nd(Long1$1.class,
		Clas_Rap.class);
	/*Dep ?done*/

	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	long Long1$1(long In);
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default void Longg1$1(
			long[] From,
			long[] To)
		{
			for(int IndX=0;
				IndX<From.length;
				IndX+=1)
			{
				To[IndX]=(Long1$1(
				From[IndX]));
			}
		}
			@Lin_DclAr @Neds_Ovrid(NEds=No)
			default long[] Longg1$1(
				long... In)
			{
				long[] Out=new long[In.length];
				Longg1$1(In,Out);

				return Out;
			}
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default void Longg1$1(Iterable<Long> From,Collection<Long> To){for(long In:From){To.add(Long1$1(In));}}
}