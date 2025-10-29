package CC.$.Q$Q;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

//import CC.Util.By.LMNt.Get_Q_By_Bool;
//import CC.$.Q$Q_LMNt.Bool$Q;
//import CC.$.Q$Q_LMNt.Q$Bool;
import java.util.Collection;

public interface Bool1$1 //extends Bool$Q,Q$Bool
{
	/*
	Clas_Rap Class=Init_StRt_Nd(Bool$Bool.class,
		Clas_Rap.class);
	/*Dep ?done*/

	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	boolean Bool1$1(boolean In);
		@Lin_DclAr @Neds_Ovrid(NEds=Nutrl)
		default void Boolg$Boolg(
			boolean[] From,
			boolean[] To)
		{
			for(int IndX=0;
				IndX<From.length;
				IndX+=1)
			{
				To[IndX]=(Bool1$1(
				From[IndX]));
			}
		}
			@Lin_DclAr @Neds_Ovrid(NEds=Nutrl)
			default boolean[] Boolg$Boolg(
				boolean... In)
			{
				boolean[] Out=new boolean[In.length];

				Boolg$Boolg(In,Out);

				return Out;
			}
		@Lin_DclAr @Neds_Ovrid(NEds=Nutrl)
		default void Boolg$Boolg(
			Iterable<Boolean> From,
			Collection<Boolean> To)
		{
			for(boolean In:From)
			{To.add(Bool1$1(In));}
		}
}