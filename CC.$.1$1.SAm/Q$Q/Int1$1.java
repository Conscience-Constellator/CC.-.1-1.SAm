package CC.$.Q$Q;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;

//import CC.$.Q$Q_LMNt.Int$Q;
//import CC.$.Q$Q_LMNt.Q$Int;
import java.util.Collection;

public interface Int1$1 //extends
//	Int$Q,
//	Q$Int
{
//	Clas_Rap Class=Init_StRt_Nd(Int1$1.class,
//		Clas_Rap.class
//	);/*Dep ?done*/

	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	int Int1$1(int In);
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default void Intg1$1(
			int[] From,
			int[] To)
		{
			for(int IndX=0;
				IndX<From.length;
				IndX+=1)
			{
				To[IndX]=(Int1$1(
				From[IndX]));
			}
		}
			@Lin_DclAr @Neds_Ovrid(NEds=No)
			default int[] Intg1$1(
				int... In)
			{
				int[] Out=new int[In.length];
				Intg1$1(In,Out);

				return Out;
			}
		@Lin_DclAr @Neds_Ovrid(NEds=No)
		default void Intg1$1(
			Iterable<Integer> From,
			Collection<Integer> To)
		{
			for(int In:From)
			{To.add(Int1$1(In));}
		}
		
	class Int1$1_Rapr implements Int1$1
	{
		public Int1$1 Rapd_Int1$1;
			@Override
			public int Int1$1(int A)
			{return Rapd_Int1$1.Int1$1(A);}

		public Int1$1_Rapr(Int1$1 Rapd)
		{this.Rapd_Int1$1=Rapd;}
	}
	class Int1$1g implements Int1$1
	{
		public Int1$1[] List;
			public static int Int1$1(int Num,Int1$1... List)
			{
				for(Int1$1 int1$1:List)
				{Num=int1$1.Int1$1(Num);}

				return Num;
			}
			@Override
			public int Int1$1(int Num)
			{return Int1$1(Num,List);}

		public Int1$1g(Int1$1... List)
		{this.List=List;}
	}
}