package CC.$.Q$Q;

//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

//import CC.$.Q$Q_LMNt.Dubl$Q;
//import CC.$.Q$Q_LMNt.Q$Dubl;
import java.util.Collection;

public interface Dubl1$1 //extends Dubl$Q,Q$Dubl
{
//	Clas_Rap Class=Init_StRt_Nd(Dubl1$1.class,
//		Clas_Rap.class
//	);/*Dep ?done*/

	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	double Dubl1$1(double In);
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default void Dublg$Dublg(
			double[] From,
			double[] To)
		{
			for(int IndX=0;
				IndX<From.length;
				IndX+=1)
			{
				To[IndX]=(Dubl1$1(
				From[IndX]));
			}
		}
			@Lin_DclAr @Neds_Ovrid(NEds=No)
			default double[] Dublg$Dublg(
				double... In)
			{
				double[] Out=new double[In.length];

				Dublg$Dublg(In,Out);

				return Out;
			}
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default void Dublg$Dublg(
			Iterable<Double> From,
			Collection<Double> To)
		{
			for(double In:From)
			{To.add(Dubl1$1(In));}
		}
}