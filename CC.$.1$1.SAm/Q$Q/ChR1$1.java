package CC.$.Q$Q;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

//import CC.$.Q$Q_LMNt.ChR$Q;
//import CC.$.Q$Q_LMNt.Q$ChR;
import java.util.Collection;

public interface ChR1$1 //extends ChR$Q,Q$ChR
{
//	Clas_Rap Class=Init_StRt_Nd(ChR$ChR.class,
//		Clas_Rap.class
//	);/*Dep ?done*/

	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	char ChR1$1(char In);
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default void ChRg$ChRg(
			char[] From,
			char[] To)
		{
			for(int IndX=0;
				IndX<From.length;
				IndX+=1)
			{
				To[IndX]=(ChR1$1(
				From[IndX]));
			}
		}
			@Lin_DclAr @Neds_Ovrid(NEds=No)
			default char[] ChRg$ChRg(char[] In)
			{
				char[] Out=new char[In.length];
				ChRg$ChRg(In,Out);

				return Out;
			}
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default void ChRg$ChRg(Iterable<Character> From,Collection<Character> To){for(char In:From){To.add(ChR1$1(In));}}
}